public class ArvoreBinaria {
    No raiz;

    public ArvoreBinaria() {
        this.raiz = new No(null);
        System.out.println("Árvore criada com sucesso");
    }

    public void inserir(Integer conteudo) {
        No novoNo = new No(conteudo);
        if(estaVazia()) {
            this.raiz = novoNo;
            System.out.println("Raiz criada com sucesso com valor: " + novoNo.getConteudo());
        } else {
            inserirRecursivo(novoNo, this.raiz);
        }
    }

    public void inserirRecursivo(No novoNo, No aux) {
        if(aux.getConteudo() > novoNo.getConteudo()) {
            if(aux.getEsquerda() == null) {
                aux.setEsquerda(novoNo);
                System.out.println("Nó " + novoNo.getConteudo() + " inserido com sucesso.");
                return;
            } else {
                inserirRecursivo(novoNo, aux.getEsquerda());
            }
        } else if (aux.getConteudo() < novoNo.getConteudo()) {
            if(aux.getDireita() == null) {
                aux.setDireita(novoNo);
                System.out.println("Nó " + novoNo.getConteudo() + " inserido com sucesso.");
                return;
            } else {
                inserirRecursivo(novoNo, aux.getDireita());
            }
        } else {
            System.out.println("Não são permitidos nós repetidos na árvore binária. O " + novoNo.getConteudo() + " já existe na árvore.");
            return;
        }
    }

    private boolean estaVazia () {
        if(this.raiz.getConteudo() == null) {
            return true;
        }
        else {
            return false;
        }
    }

    public void percurso(String percurso) {
        if(estaVazia()) {
            System.out.println("A árvore não existe.");
            return;
        }

        switch (percurso) {
            case("Pre"):
                System.out.println("Executando a árvore em pré ordem.");
                this.preOrdem(this.raiz);
                break;
            case("Em"):
                System.out.println("Executando a árvore em ordem.");
                this.emOrdem(this.raiz);
                break;
            case("Pos"):
                System.out.println("Executando a árvore em pós ordem.");
                this.posOrdem(this.raiz);
                break;
            default:
                System.out.println("Percurso inexistente!");
                break;

        }
    }

//-----------------Trabalho Ricardo

    private No buscar(No no, Integer valor) {
        if(no == null || no.getConteudo().equals(valor)) {
        return no;
        }
        if(valor < no.getConteudo()) {
            return buscar(no.getEsquerda(), valor);
        } else {
            return buscar(no.getDireita(), valor);
        }
    }

    private No removerFolha(No no, Integer valor) {
        if(no == null) {
            return null;
        }
        if(valor < no.getConteudo()) {
            no.setEsquerda(removerFolha(no.getEsquerda(), valor));
        }
        else if(valor > no.getConteudo()) {
            no.setDireita(removerFolha(no.getDireita(), valor));
        }
        else {
            if(no.getEsquerda() == null && no.getDireita() == null) {
            return null;
            }
        }
        return no;
    }

    private No removerUmFilho(No no, Integer valor) {
        if(no == null) {
            return null;
        }
        if(valor < no.getConteudo()) {
            no.setEsquerda(removerUmFilho(no.getEsquerda(), valor));
        }
        else if(valor > no.getConteudo()) {
            no.setDireita(removerUmFilho(no.getDireita(), valor));
        }
        else {
            if(no.getEsquerda() == null) {
                return no.getDireita();
            }
        if(no.getDireita() == null) {
            return no.getEsquerda();
        }
        }
    return no;
    }
    
    private No removerDoisFilhos(No no, Integer valor) {
        if(no == null) {
            return null;
        }
        if(valor < no.getConteudo()) {
            no.setEsquerda(removerDoisFilhos(no.getEsquerda(), valor));
        }
        else if(valor > no.getConteudo()) {
            no.setDireita(removerDoisFilhos(no.getDireita(), valor));
        }
        else {
            if(no.getEsquerda() != null && no.getDireita() != null) {
                No sucessor = menorValor(no.getDireita());
                no.setConteudo(sucessor.getConteudo());
                no.setDireita(removerDoisFilhos(no.getDireita(), sucessor.getConteudo()));
                }
            }
        return no;
    }

    private No menorValor(No no) {
        No aux = no;
        while(aux.getEsquerda() != null) {
            aux = aux.getEsquerda();
        }
        return aux;
    }

    private void removerRaiz() {
        if(this.raiz == null) {
            return;
        }
        if(raiz.getEsquerda() == null && raiz.getDireita() == null) {
            raiz = new No(null);
            return;
        }
        if(raiz.getEsquerda() != null && raiz.getDireita() != null) {
            No sucessor = menorValor(raiz.getDireita());
            raiz.setConteudo(sucessor.getConteudo());
            raiz.setDireita(removerDoisFilhos(raiz.getDireita(), sucessor.getConteudo()));
        }
        else if(raiz.getEsquerda() != null) {
            raiz = raiz.getEsquerda();
        }
        else {
            raiz = raiz.getDireita();
        }
    }

//-----------------Trabalho Ricardo

    private void posOrdem(No no) {
        if(no == null) {
            return;
        }
        posOrdem(no.getEsquerda());
        posOrdem(no.getDireita());
        System.out.println(no.getConteudo());
    }

    private void preOrdem(No no) {
        if(no == null) {
            return;
        }
        System.out.println(no.getConteudo());
        preOrdem(no.getEsquerda());
        preOrdem(no.getDireita());
    }

    private void emOrdem(No no) {
        if(no == null) {
            return;
        }
        emOrdem(no.getEsquerda());
        System.out.println(no.getConteudo());
        emOrdem(no.getDireita());
    }
}