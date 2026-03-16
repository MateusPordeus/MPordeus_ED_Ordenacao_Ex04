package biblioteca.quicksort.mpordeus;

public class OperacoesQuick {

	public OperacoesQuick() {
		super();
	}
	
	public int[] FQuickSort(int vetor[], int ini, int fim) {
		if(fim > ini) {
			int pivoFixo = FDivideQuick(vetor, ini, fim);
			FQuickSort(vetor, ini, pivoFixo - 1); //Subdivisão esquerda
			FQuickSort(vetor, pivoFixo + 1, fim); //Subdivisão direita
		}
		return vetor;
	}
	
	private int FDivideQuick(int vet[], int ini, int fim) {
		int pivo = vet[ini];
		int pEsquerda = (ini + 1);
		int pDireita = fim;
		
		while(pEsquerda <= pDireita) {
			while(pEsquerda <= pDireita && vet[pEsquerda] <= pivo) {
				pEsquerda++;
			}
			while(pDireita >= pEsquerda && vet[pDireita] > pivo) {
				pDireita--;
			}
			if(pEsquerda < pDireita) {
				trocar(vet, pEsquerda, pDireita);
				pEsquerda++;
				pDireita--;
			}
		}
		trocar(vet, ini, pDireita);
		return pDireita;
	}
	
	private void trocar(int vet[], int i, int j) {
		int aux = vet[i];
		vet[i] = vet[j];
		vet[j] = aux;
	}
	
}	