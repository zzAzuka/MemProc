class MemoryManager {

	private class Partition {

		private int size = 64;
		private boolean isFree = true;
		private int currentPID = -1;
		private int startAddress = -1;

		Partition(int size, int startAddress) {
			this.size = size;
			this.startAddress = startAddress;
		}
	}

	Partition[] partitions = {};
	int totalMemoryMB;
	int partitionSizeMB;

	MemoryManager(int totalMemoryMB, int partitionSizeMB) {
		this.totalMemoryMB = totalMemoryMB;
		this.partitionSizeMB = partitionSizeMB;

		int numberOfPartitions = totalMemoryMB / partitionSizeMB;

		partitions = new Partition[numberOfPartitions];

		for (int i = 0; i < numberOfPartitions; i++) {
			Partition newPartition = new Partition(
				partitionSizeMB,
				(partitionSizeMB * i)
			);
			partitions[i] = newPartition;
		}
	}

	public synchronized int allocate(Process p) {
		for (Partition partition : partitions) {
			if (partition.isFree && (partition.size >= partitionSizeMB)) {
				partition.isFree = false;
				partition.currentPID = p.getPID();
				return partition.startAddress;
			}
		}
		return -1;
	}

	public synchronized void deallocate(int pid) {
		for (Partition partition : partitions) {
			if (partition.currentPID == pid) {
				partition.isFree = true;
				partition.currentPID = -1;
			}
		}
		System.out.println("\nDeallocated Process: " + pid);
	}
}
