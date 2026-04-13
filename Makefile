JC = javac
JAVA = java
JFLAGS = -g
SRC_DIR = .
BUILD_DIR = build
JAVA_FILES = Agua.java \
	Batalla.java \
	Dragon.java \
	Entrenador.java \
	Fuego.java \
	Javaling.java \
	Jugador.java \
	Main.java \
	Movimiento.java \
	Objeto.java \
	Piso.java \
	Planta.java \
	Tipo.java
MAIN_CLASS = Main
all: prepare compile
prepare:
	mkdir -p $(BUILD_DIR)
compile: prepare
	$(JC) $(JFLAGS) -d $(BUILD_DIR) -sourcepath $(SRC_DIR) $(JAVA_FILES)
run: all
	$(JAVA) -cp $(BUILD_DIR) $(MAIN_CLASS)
clean:
	echo "Cleaning project..."
	rm -rf $(BUILD_DIR)
	echo "Clean complete."
.PHONY: all prepare compile run clean