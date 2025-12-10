package de.dkfz.esr.kc_dto.adapter;



import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import de.dkfz.esr.kc_dto.kc_pool.Transcript;
import java.io.IOException;

public class TranscriptGSONAdapterFactory implements TypeAdapterFactory {

	@Override
	@SuppressWarnings("unchecked")
	public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
		if (type.getRawType() != Transcript.class) {
			return null;
		}

		TypeAdapter<Transcript> defaultAdapter = (TypeAdapter<Transcript>) gson.getDelegateAdapter(
				this, type);
		return (TypeAdapter<T>) new TranscriptAdapter(defaultAdapter);
	}

	public class TranscriptAdapter extends TypeAdapter<Transcript> {

		protected TypeAdapter<Transcript> defaultAdapter;


		public TranscriptAdapter(TypeAdapter<Transcript> defaultAdapter) {
			this.defaultAdapter = defaultAdapter;
		}

		@Override
		public void write(JsonWriter out, Transcript value) throws IOException {
			defaultAdapter.write(out, value);
		}

		@Override
		public Transcript read(JsonReader in) throws IOException {
            /* 
            This is the critical part. So if the value is a string,
            Skip it (no exception) and return null.
            */
			if (in.peek() == JsonToken.STRING) {
				in.skipValue();
				return null;
			}
			return defaultAdapter.read(in);
		}
	}
}
