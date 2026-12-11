public class AlarmClockRadio {

	private AlarmClock alarmClock;
	private Radio radio;

	public AlarmClockRadio(int hour, int minute, String period, int alarmHour, int alarmMinute, String alarmPeriod,
			String radioStation) {
		alarmClock = new AlarmClock(hour, minute, period, alarmHour, alarmMinute, alarmPeriod);
		radio = new Radio(radioStation);
	}

	public String getRadioStation() {
		return radio.getCurrentRadioStation();
	}

	public void setRadioStation(String radioStation) {
		radio.setCurrentRadioStation(radioStation);
	}

	public String getCurrentTime() {
		return alarmClock.getCurrentTime();
	}

	public void setCurrentTime(int hour, int minute, String period) {
		alarmClock.setCurrentTime(hour, minute, period);
	}

	public String getAlarm() {
		return alarmClock.getAlarm();
	}

	public void setAlarm(int hour, int min, String period) {
		alarmClock.setAlarm(hour, min, period);
	}

	public void turnRadioOn() {
		radio.turnRadioOn();
	}

	public void turnRadioOff() {
		radio.turnRadioOff();
	}

	public void tick() {
		alarmClock.tick();
	}

	public void turnAlarmOn() {
		alarmClock.turnAlarmOn();
		System.out.println("The alarm is set to " + getAlarm() + ".");
		System.out.println("The radio is set to " + getRadioStation() + ".");
	}

	public void turnAlarmOff() {
		alarmClock.turnAlarmOff();
	}

	public boolean checkAlarm() {
		if (alarmClock.checkAlarm()) {
			System.out.println("The radio is playing " + getRadioStation() + ".");
			turnRadioOn();
		}
		return alarmClock.checkAlarm();
	}

	public void snooze() {
		alarmClock.snooze();
		turnRadioOff();
	}

	public void shutOffAlarm() {
		alarmClock.shutOffAlarm();
		turnRadioOff();
	}

}
