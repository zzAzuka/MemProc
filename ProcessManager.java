import java.util.ArrayList;

class ProcessManager {

	MemoryManager memoryManager;

	ProcessManager(MemoryManager memoryManager) {
		this.memoryManager = memoryManager;
	}

	private ArrayList<Process> processList = new ArrayList<Process>();

	public Process createProcess(String name, int priority) {
		Process currProcess = new Process(name, priority);
		int addressProc = memoryManager.allocate(currProcess);

		if (addressProc != -1) {
			currProcess.setState(Process.State.READY);
			processList.add(currProcess);

			System.out.println("Process: " + name + " Has been created!");
			return currProcess;
		} else {
			throw new RuntimeException("No memory left!");
		}
	}

	public void printProcessTable() {
		System.out.println("\nCurrent Running Processes!");
		for (Process p : processList) {
			System.out.println("Process ID: " + p.getPID());
			System.out.println("Process Name: " + p.getName());
			System.out.println("Process State: " + p.getState());
		}
	}

	public void schedule() {
		ArrayList<Process> readyProcesses = new ArrayList<Process>();
		for (Process p : processList) {
			if (p.getState() == Process.State.READY) {
				readyProcesses.add(p);
				//System.out.println("Process: " + p.getName() + " is Ready!");
			}
		}

		if (readyProcesses.size() == 0) {
			System.out.println("No Ready Processes!");
			return;
		}

		int lowestPriority = 999;
		Process processToRun = null;

		for (Process p : readyProcesses) {
			if (p.getPriority() < lowestPriority) {
				lowestPriority = p.getPriority();
				processToRun = p;
			} else if (p.getPriority() == lowestPriority) {
				if (p.getPID() < processToRun.getPID()) {
					lowestPriority = p.getPriority();
					processToRun = p;
				}
			}
		}
		processToRun.setState(Process.State.RUNNING);

		//System.out.println("Process ID: " + processToRun.getPID());
		//System.out.println("Process Name: " + processToRun.getName());
		//System.out.println("Process State: " + processToRun.getState());
	}
}
