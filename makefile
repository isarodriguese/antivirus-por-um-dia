# Compila, executa e limpa o projeto "Antivírus por um dia"

JAVAC = javac
JAVA  = java
MAIN  = Principal

# make (ou make compilar): compila todos os .java
compilar:
	$(JAVAC) *.java

# make rodar: compila e executa o jogo
rodar: compilar
	$(JAVA) $(MAIN)

# make clean: apaga todos os .class gerados
clean:
	rm -f *.class

.PHONY: compilar rodar clean