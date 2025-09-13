package exercice1;

import java.util.Objects;

public class Quadruplet<T> {
	    private T premier, second, troisieme, quatrieme;

	    public Quadruplet(T premier, T second, T troisieme, T quatrieme) {
	        this.premier = premier;
	        this.second = second;
	        this.troisieme = troisieme;
	        this.quatrieme = quatrieme;
	    }

	    public T getPremier()   { return premier; }
	    public T getSecond()    { return second; }
	    public T getTroisieme() { return troisieme; }
	    public T getQuatrieme() { return quatrieme; }

	    public void affiche() {
	        System.out.println("Quadruplet : [" + premier + ", " + second + ", " 
	                           + troisieme + ", " + quatrieme + "]");
	    }

	    @Override
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (!(o instanceof Quadruplet<?> other)) return false;
	        return Objects.equals(premier, other.premier)
	            && Objects.equals(second, other.second)
	            && Objects.equals(troisieme, other.troisieme)
	            && Objects.equals(quatrieme, other.quatrieme);
	    }

	    @Override
	    public int hashCode() {
	        return Objects.hash(premier, second, troisieme, quatrieme);
	    }
	}


