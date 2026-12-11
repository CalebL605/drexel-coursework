public class main {
	public static void main(String[] args) {
		AlarmClockRadio myClock = new AlarmClockRadio(8, 0, "AM", 8, 5, "AM", "1060 AM");

		myClock.turnAlarmOn();
		while (!myClock.checkAlarm()) {
			myClock.tick();
		}

		myClock.snooze();
		while (!myClock.checkAlarm()) {
			myClock.tick();
		}

		myClock.shutOffAlarm();
		myClock.turnAlarmOff();

		myClock.setAlarm(8, 55, "AM");
		myClock.getAlarm();

		myClock.turnAlarmOn();
		while (!myClock.checkAlarm()) {
			myClock.tick();
		}

		myClock.snooze();
		while (!myClock.checkAlarm()) {
			myClock.tick();
		}

		myClock.shutOffAlarm();
		myClock.turnAlarmOff();
	}
}
