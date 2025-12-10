/*
 * Copyright (c) 2021. Medizinische Informatik in der Translationalen Onkologie,
 * Deutsches Krebsforschungszentrum in Heidelberg
 *
 * This program is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Affero General Public License as published by the Free
 * Software Foundation; either version 3 of the License, or (at your option) any
 * later version.
 *
 * This program is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU General Public License for more
 * details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program; if not, see http://www.gnu.org/licenses.
 *
 * Additional permission under GNU GPL version 3 section 7:
 *
 * If you modify this Program, or any covered work, by linking or combining it
 * with Jersey (https://jersey.java.net) (or a modified version of that
 * library), containing parts covered by the terms of the General Public
 * License, version 2.0, the licensors of this Program grant you additional
 * permission to convey the resulting work.
 */

package de.dkfz.esr.kc_dto.utility;



import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import java.util.UUID;

/**
 *
 */
public class UUIDv5Generator {

	public static final UUID NAMESPACE_DNS = UUID.fromString("6ba7b810-9dad-11d1-80b4-00c04fd430c8");
	public static final UUID NAMESPACE_URL = UUID.fromString("6ba7b811-9dad-11d1-80b4-00c04fd430c8");
	public static final UUID NAMESPACE_OID = UUID.fromString("6ba7b812-9dad-11d1-80b4-00c04fd430c8");
	public static final UUID NAMESPACE_X500 = UUID.fromString("6ba7b814-9dad-11d1-80b4-00c04fd430c8");
	public static final UUID NAMESPACE_NIL = UUID.fromString("00000000-0000-0000-0000-000000000000");
	private static final Charset UTF8 = StandardCharsets.UTF_8;

	/**
	 *
	 */
	public static UUID nameUUIDFromNamespaceAndString(UUID namespace, String name) {
		return nameUUIDFromNamespaceAndBytes(namespace,
				Objects.requireNonNull(name, "name == null").getBytes(UTF8));
	}

	/**
	 *
	 */
	public static UUID nameUUIDFromNamespaceAndBytes(UUID namespace, byte[] name) {
		MessageDigest md;
		try {
			md = MessageDigest.getInstance("SHA-1");
		} catch (NoSuchAlgorithmException nsae) {
			throw new InternalError("SHA-1 not supported");
		}
		md.update(toBytes(Objects.requireNonNull(namespace, "namespace is null")));
		md.update(Objects.requireNonNull(name, "name is null"));
		byte[] sha1Bytes = md.digest();
		sha1Bytes[6] &= 0x0f;  /* clear version        */
		sha1Bytes[6] |= 0x50;  /* set to version 5     */
		sha1Bytes[8] &= 0x3f;  /* clear variant        */
		sha1Bytes[8] |= 0x80;  /* set to IETF variant  */
		return fromBytes(sha1Bytes);
	}

	/**
	 *
	 */
	private static UUID fromBytes(byte[] data) {
		// Based on the private UUID(bytes[]) constructor
		long msb = 0;
		long lsb = 0;
		assert data.length >= 16;
		for (int i = 0; i < 8; i++) {
			msb = (msb << 8) | (data[i] & 0xff);
		}
		for (int i = 8; i < 16; i++) {
			lsb = (lsb << 8) | (data[i] & 0xff);
		}
		return new UUID(msb, lsb);
	}

	/**
	 *
	 */
	private static byte[] toBytes(UUID uuid) {
		// inverted logic of fromBytes()
		byte[] out = new byte[16];
		long msb = uuid.getMostSignificantBits();
		long lsb = uuid.getLeastSignificantBits();
		for (int i = 0; i < 8; i++) {
			out[i] = (byte) ((msb >> ((7 - i) * 8)) & 0xff);
		}
		for (int i = 8; i < 16; i++) {
			out[i] = (byte) ((lsb >> ((15 - i) * 8)) & 0xff);
		}
		return out;
	}
}
