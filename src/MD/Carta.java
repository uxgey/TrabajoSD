package MD;

import java.io.Serializable;

public abstract class Carta implements Serializable {
	
	private static final long serialVersionUID = 1L;

	protected Carta() {}
	
	public abstract boolean equals(Object c);
	
	public abstract String toString();

}
