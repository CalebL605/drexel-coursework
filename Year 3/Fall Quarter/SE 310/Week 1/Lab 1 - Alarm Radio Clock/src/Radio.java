public class Radio {

	private String currentRadioStation;
	private boolean isRadioOn;

	public Radio(String radioStation) {
		currentRadioStation = radioStation;
		isRadioOn = false;
	}

	public String getCurrentRadioStation() {
		return currentRadioStation;
	}

	public void setCurrentRadioStation(String currentRadioStation) {
		this.currentRadioStation = currentRadioStation;
	}

	public boolean isRadioOn() {
		return isRadioOn;
	}

	public void turnRadioOn() {
		isRadioOn = true;
	}

	public void turnRadioOff() {
		isRadioOn = false;
	}
}
