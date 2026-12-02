import java.util.ArrayList;
import java.util.List;

public class DataChunker {
    private String delim;

    public DataChunker(String delim) {
        this.delim = delim;
    }

    public String[] chunkData(String[] data, int numberOfChunks) {
        List<String[]> rawChunkedData = new ArrayList<>();
        int dataLength = data.length;
        int itemsPerChunk = dataLength / numberOfChunks;
        int remainingItems = dataLength % numberOfChunks;
        int idx = 0;

        // For some value (n/k), (n%k) < k iff n,k > 0
        // We can then add 1 to each end idx slice until the
        // remainder is 0, and overflow wont happen
        for (int i = 0; i < numberOfChunks; i++) {
            if (remainingItems > 0) {
                rawChunkedData.add(sliceData(data, idx, idx + itemsPerChunk + 1));
                remainingItems--;
                idx = idx + itemsPerChunk + 1;
            } else {
                rawChunkedData.add(sliceData(data, idx, idx + itemsPerChunk));
                idx = idx + itemsPerChunk;
            }
        }

        // Transform the List into a String[] of delimiter joined
        // strings
        String[] chunkedData = new String[numberOfChunks];
        for (int i = 0; i < numberOfChunks; i++) {
            chunkedData[i] = joinStringArrayToDelim(rawChunkedData.get(i));
        }

        return chunkedData;
    }

    private String[] sliceData(String[] data, int startIDX, int endIDX) {
        String[] slice = new String[endIDX - startIDX];
        for (int i = startIDX, k = 0; i < endIDX; i++, k++) {
            slice[k] = data[i];
        }
        return slice;
    }

    private String joinStringArrayToDelim(String[] data) {
        return String.join(this.delim, data);
    }
}
