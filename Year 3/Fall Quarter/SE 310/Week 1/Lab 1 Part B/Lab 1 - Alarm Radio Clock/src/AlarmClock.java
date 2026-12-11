public class AlarmClock extends Clock {

	private int alarmHour;
	private int alarmMinute;
	private String alarmPeriod;
	private String alarmTime;
	private boolean isAlarmOn;
	private int snoozeCounter;

	public AlarmClock(int hour, int minute, String period, int alarmHour, int alarmMinute, String alarmPeriod) {
		super(hour, minute, period);
		this.snoozeCounter = 0;
		setAlarm(alarmHour, alarmMinute, alarmPeriod);
	}

	public String getAlarm() {
		return alarmTime;
	}

	public void setAlarm(int alarmHour, int alarmMinute, String alarmPeriod) {
		this.alarmHour = alarmHour;
		this.alarmMinute = alarmMinute;
		this.alarmPeriod = alarmPeriod;

		if (alarmMinute < 10) {
			this.alarmTime = alarmHour + ":0" + alarmMinute + " " + alarmPeriod;
		} else {
			this.alarmTime = alarmHour + ":" + alarmMinute + " " + alarmPeriod;
		}
	}

	public boolean isAlarmOn() {
		return isAlarmOn;
	}

	public void turnAlarmOn() {
		if (isAlarmOn()) {
			System.out.println("Alarm is already on.");
		} else {
			this.isAlarmOn = true;
			System.out.println("Initial Time: " + super.getCurrentTime());
		}
	}

	public void turnAlarmOff() {
		if (!isAlarmOn()) {
			System.out.println("Alarm is already off.");
		} else {
			this.isAlarmOn = false;
		}
	}

	public boolean checkAlarm() {
		return alarmTime.equals(super.getCurrentTime());
	}

	public void snooze() {
		this.alarmMinute += 9;
		if (this.alarmMinute >= 60) {
			this.alarmHour += 1;
			this.alarmMinute -= 60;

			if (this.alarmHour == 12) {
				if (this.alarmPeriod.equals("AM")) {
					this.alarmPeriod = "PM";
				} else {
					this.alarmPeriod = "AM";
				}
			} else if (this.alarmHour == 13) {
				this.alarmHour = 1;
			}
		}
		this.snoozeCounter += 1;
		setAlarm(this.alarmHour, this.alarmMinute, this.alarmPeriod);
		System.out.println("Snooze was pressed.");
	}

	public void shutOffAlarm() {
		this.alarmMinute -= this.snoozeCounter * 9;
		if (this.alarmMinute < 0) {
			this.alarmHour = this.alarmHour - 1 + this.alarmMinute / 60;
			this.alarmMinute = 60 + this.alarmMinute % 60;
			if (this.alarmHour < 1) {
				if (this.alarmHour < 0 && this.alarmPeriod.equals("AM")) {
					this.alarmPeriod = "PM";
				} else if (this.alarmHour < 0 && this.alarmPeriod.equals("PM")) {
					this.alarmPeriod = "AM";
				}
				this.alarmHour = 12 + this.alarmHour;
			}
		}
		this.snoozeCounter = 0;
		setAlarm(alarmHour, alarmMinute, alarmPeriod);
		System.out.println("The alarm was shut off.");
	}
}
