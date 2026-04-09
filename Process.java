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
	private int priority;
	private int burstTime;

	Process(String name, int priority, int burstTime) {
		pidCounter += 1;
		this.pid = pidCounter;
		this.name = name;
		this.state = State.NEW;
		this.priority = priority;
		this.burstTime = burstTime;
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

	public int getPriority() {
		return this.priority;
	}

	public int getBurstTime() {
		return this.burstTime;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setState(State state) {
		this.state = state;
	}
}
