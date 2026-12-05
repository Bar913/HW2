package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] items;
	private int size;

	public NaiveInventory() {
		items = new Collectible[INITIAL_CAPACITY];
    	size = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (size == items.length){
			Collectible[] newItems = new Collectible[items.length * 2];
			for (int i = 0; i < items.length; i++){
				newItems[i] = items[i];
			}
			items = newItems;
		}
		items[size] = collectible;
		size++;
	}

	@Override
	public float getTotalWeight() {
		float sum_weight = 0;
		for (int i = 0; i < size; i++){
				sum_weight += items[i].getWeight();
			}
		return sum_weight;
	}

	@Override
	public int getCurrentCount() {
		return size;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return items;
	}
}
