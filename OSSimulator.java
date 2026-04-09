class OSSimulator {

	public static void main(String args[]) throws InterruptedException {
		MemoryManager memoryManager = new MemoryManager(256, 4);
		ProcessManager processManager = new ProcessManager(memoryManager);

		//Creation of Processes
		processManager.createProcess("Chrome", 2, 5);
		processManager.createProcess("Spotify", 1, 3);
		processManager.createProcess("Terminal", 3, 7);

		//Call the Process Scheduler
		processManager.schedule();
		processManager.schedule();
		processManager.schedule();
		processManager.schedule(); //Last Case doesn't run anything as there are no running processes

		//Process Table
		processManager.printProcessTable();
	}
}
