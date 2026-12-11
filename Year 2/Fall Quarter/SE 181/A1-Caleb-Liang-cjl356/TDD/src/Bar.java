public class Bar {
	private int tab;

	public int getTab() {
		return tab;
	}

	public void addBeverage(Beverage beverage) {
		tab += beverage.getPrice();
	}
}
