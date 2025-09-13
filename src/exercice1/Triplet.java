package exercice1;


/**
 * Classe générique Triplet pour stocker trois objets du même type.
 * @param <T> le type des trois éléments
 */
public class Triplet<T> {
   private  T premier;
   private  T second;
   private  T troisieme;

   /** Constructeur principal */
   public Triplet(T premier, T second, T troisieme) {
       this.premier    = premier;
       this.second     = second;
       this.troisieme  = troisieme;
   }

   /** Accesseur du premier élément */
   public T getPremier() {
       return premier;
   }

   /** Accesseur du second élément */
   public T getSecond() {
       return second;
   }

   /** Accesseur du troisième élément */
   public T getTroisieme() {
       return troisieme;
   }

   /** Affiche les trois éléments */
   public void affiche() {
       System.out.println("Triplet : ["
           + premier + ", "
           + second + ", "
           + troisieme + "]");
   }
   
   
   
   /** 
    * Échange deux éléments du triplet (positions 1, 2, 3).
    * @param i position du premier élément (1..3)
    * @param j position du deuxième élément (1..3)
    */
   public void swap(int i, int j) {
       if (i < 1 || i > 3 || j < 1 || j > 3) {
           throw new IllegalArgumentException("Index doit être entre 1 et 3");
       }

       T temp;
       if (i == 1 && j == 2) {
           temp = premier; premier = second; second = temp;
       } else if (i == 1 && j == 3) {
           temp = premier; premier = troisieme; troisieme = temp;
       } else if (i == 2 && j == 3) {
           temp = second; second = troisieme; troisieme = temp;
       }
   }
   
   @Override
   public boolean equals(Object o) {
       if (this == o) return true;
       if (!(o instanceof Triplet<?> other)) return false;
       return java.util.Objects.equals(premier, other.premier)
           && java.util.Objects.equals(second, other.second)
           && java.util.Objects.equals(troisieme, other.troisieme);
   }

   @Override
   public int hashCode() {
       return java.util.Objects.hash(premier, second, troisieme);
   }

}
