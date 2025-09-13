package exercice2;

import java.util.Arrays;
import java.util.List;

/**
 * Classe générique TripletH pour trois objets de types potentiellement distincts.
 * @param <A> type du premier élément
 * @param <B> type du second élément
 * @param <C> type du troisième élément
 */
public class TripletH<A extends Comparable<A>, 
                      B extends Comparable<B>, 
                      C extends Comparable<C>> {
             private final A premier;
             private final B second;
             private final C troisieme;

   /** Constructeur principal */
   public TripletH(A premier, B second, C troisieme) {
       this.premier    = premier;
       this.second     = second;
       this.troisieme  = troisieme;
   }

   public A getPremier()    { return premier; }
   public B getSecond()     { return second; }
   public C getTroisieme()  { return troisieme; }

   public void affiche() {
       System.out.println("TripletH : ["
           + premier + ", "
           + second  + ", "
           + troisieme + "]");
   }
   
   public List<Object> toList() {
	    return Arrays.asList(premier, second, troisieme);
	}
}
