class Process {

	private static int pidCounter = 0;

	enum State {
		NEW,
		READY,
		RUNNING,
		WAITING,
		TERMINATED,
	}

	private int pid;
	private String name;
	private State state;

	Process(String processName) {
		pidCounter += 1;
		this.pid = pidCounter;
		this.name = processName;
		this.state = State.NEW;
	}

	public int getPID() {
		return this.pid;
	}

	public String getName() {
		return this.name;
	}

	public State getState() {
		return this.state;
	}

	public void setName(String processName) {
		this.name = processName;
	}

	public void setState(State processState) {
		this.state = processState;
	}
}
