package idGenerator;

import java.nio.ByteBuffer;
import java.util.UUID;

public final class DeterministicIdGenerator {
    private DeterministicIdGenerator() {
    }

    public static String vpiId(long seed, long index) {
        byte[] seedBytes = ByteBuffer.allocate(Long.BYTES).putLong(seed).array();
        byte[] idxBytes = ByteBuffer.allocate(Long.BYTES).putLong(index).array();
        
        
        // Mutating the data array to contain both seedBytes and idxBytes side by side for UUID md5 hashing
        // This is our composite key that will be used in the UUID function
        byte[] compositeNameKeyForUUID = new byte[seedBytes.length + idxBytes.length];
        System.arraycopy(seedBytes, 0, compositeNameKeyForUUID, 0, seedBytes.length);
        System.arraycopy(idxBytes, 0, compositeNameKeyForUUID, seedBytes.length, idxBytes.length);
        
        // Create the UUID based on our composite key 
        UUID uuid = UUID.nameUUIDFromBytes(compositeNameKeyForUUID);
        return uuid.toString().replace("-", "").toUpperCase();
    }
    
    
    
}