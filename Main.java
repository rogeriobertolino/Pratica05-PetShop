public class Main {

    public static void main(String[] args) {
        Pet pet1 = new Pet("Thor", "Cachorro", 4, 80.00);
        Pet pet2 = new Pet("Mimi", "Gato", 2, 60.00);
        Pet pet3 = new Pet("Pipoca", "Coelho", 3, 50.00);

        System.out.println("=== PET SHOP DEVOPS ===");

        Pet[] pets = { pet1, pet2, pet3 };
        for (Pet pet : pets) {
            System.out.println();
            pet.exibirInformacoes();
            System.out.println("Valor com desconto: R$ " + pet.calcularValorComDesconto());
        }
    }
}
