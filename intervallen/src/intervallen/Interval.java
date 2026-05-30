package intervallen;




/**
 * Elke instantie van deze klasse slaat een interval met gehele ondergrens en gehele bovengrens op.
 * 
 * @invar De lengte is niet negatief.
 * 	| 0<=getLength()   //publieke invarianten
 * @invar
 * 	| getLength()==getBovengrens() - getOndergrens()
 * @invar | getBovengrens()>=getOndergrens()
 *
 */

public class Interval {
	/**  // private velden
	 * @invar | bovengrens>=0 && ondergrens>=0
	 * @invar | bovengrens>=ondergrens
	 */
	private int ondergrens;
	private int bovengrens;

	public int getOndergrens() {return ondergrens;}
	public int getBovengrens() {
		return bovengrens;
	}
	public int getLength() {
		return bovengrens-ondergrens;
	}
	
	
	/**
	 * Initialiseert het object met de geven onder- en bovengrens.
	 * @throws IllegalArgumentException
	 * 	| ondergrens > bovengrens
	 * @post | getLength()== bovengrens-ondergrens
	 * @post | getOndergrens() == ondergrens
	 * @post | getBovengrens()== bovengrens
	 */
	
	public Interval(int ondergrens, int bovengrens){
		if (ondergrens > bovengrens)
			throw new IllegalArgumentException(
					" 'Ondergrens' is groter dan"+ "'bovengrens'" 
					);
		this.ondergrens=ondergrens;
		this.bovengrens=bovengrens;
		
	}
	
	/**
	 * Stelt de ondergrens van het interval in op de gegeven waarden
	 * @pre | ondergrens <=getBovengrens()
	 * @mutates |this
	 * @post | getOndergrens()== ondergrens
	 * @post |getBovengrens()==old(getBovengrens())
	 */
	public void setOndergrens(int ondergrens) {
	this.ondergrens=ondergrens;
}
	/**
	 * Stelt de bovengrens van het interval in op de gegeven waarde
	 * @pre | bovengrens >= getOndergrens()
	 * @mutates this
	 * @post | getBovengrens() == bovengrens  //nieuwe toestand specifiëren
	 * @post | getOndergrens()==old(getOndergrens())
	 */
	public void setBovengrens(int bovengrens) {
	this.bovengrens=bovengrens;
}

	
}
