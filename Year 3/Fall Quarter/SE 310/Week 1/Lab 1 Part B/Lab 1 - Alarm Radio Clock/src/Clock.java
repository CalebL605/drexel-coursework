public class Clock {

	private int hour;
	private int minute;
	private String period;
	private String currentTime;

	public Clock(int hour, int minute, String period) {
		setCurrentTime(hour, minute, period);
	}

	public String getCurrentTime() {
		return this.currentTime;
	}

	public void setCurrentTime(int hour, int minute, String period) {
		this.hour = hour;
		this.minute = minute;
		this.period = period;

		if (minute < 10) {
			this.currentTime = hour + ":0" + minute + " " + period;
		} else {
			this.currentTime = hour + ":" + minute + " " + period;
		}
	}

	public void tick() {
		this.minute++;
		if (this.minute == 60) {
			this.minute = 0;
			this.hour++;

			if (this.hour == 12) {
				if (this.period.equals("AM")) {
					this.period = "PM";
				} else {
					this.period = "AM";
				}
			} else if (this.hour == 13) {
				this.hour = 1;
			}
		}
		setCurrentTime(this.hour, this.minute, this.period);
		System.out.println(getCurrentTime());
	}
}
