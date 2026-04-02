import java.util.ArrayList;

class ProcessManager {

	private ArrayList<Process> processList = new ArrayList<Process>();

	public Process createProcess(String name) {
		Process currProcess = new Process(name);
		processList.add(currProcess);
		System.out.println("Process: " + name + "Has been created!");
		return currProcess;
	}

	public void printProcessTable() {
		System.out.println("Current Running Processes!");
		for (Process p : processList) {
			System.out.println("Process ID: " + p.getPID());
			System.out.println("Process Name: " + p.getName());
			System.out.println("Process State: " + p.getState());
		}
	}
}
