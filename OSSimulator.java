class OSSimulator {

	public static void main(String args[]) throws InterruptedException {
		MemoryManager memoryManager = new MemoryManager(256, 4);
		ProcessManager processManager = new ProcessManager(memoryManager);

		//Creation of Processes
		processManager.createProcess("Chrome", 2);
		processManager.createProcess("Spotify", 1);
		processManager.createProcess("Terminal", 3);

		//Call the Process Scheduler
		processManager.schedule();

		//Process Table
		processManager.printProcessTable();
	}
}
