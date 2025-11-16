# Java Compiler, Java Virtual Machine, JUnit Console, and JUnit Libraries
JavaC  = javac
JavaVM = java
JUnitC = ./zapsdtest/zjunit/junit-platform-console-standalone-1.12.1.jar
JUnitL = ./zapsdtest/zjunit/*
OutDir = out/

# Source files
MainSrc := Main.java
APSDSrc := $(shell find apsd -name "*.java")
TestSrc := $(shell find zapsdtest -name "*.java")

# Class files
MainCls := $(patsubst %.java,$(OutDir)%.class,$(MainSrc))
APSDCls := $(patsubst %.java,$(OutDir)%.class,$(APSDSrc))
TestCls := $(patsubst %.java,$(OutDir)%.class,$(TestSrc))

# Phony targets
.PHONY: all main run test runtest clean

# Default target
all: main

# Compile main and apsd sources
main: $(MainCls) $(APSDCls)
	@echo "Run with: make run"

# Execute main
run: main
	$(JavaVM) -cp $(OutDir) Main

# Compile tests and apsd sources
test: $(TestCls) $(APSDCls)
	@echo "Run tests with: make runtest"

# Execute JUnit tests
runtest: test
	$(JavaVM) -jar $(JUnitC) execute --scan-class-path --details tree \
		--class-path $(OutDir)

# Build groups with a single javac invocation
$(MainCls): $(MainSrc) $(APSDCls)
	$(JavaC) -d $(OutDir) -cp $(OutDir) $(MainSrc)

$(APSDCls): $(APSDSrc)
	$(JavaC) -d $(OutDir) -cp $(OutDir) $(APSDSrc)

$(TestCls): $(TestSrc) $(APSDCls)
	$(JavaC) -d $(OutDir) -cp "$(OutDir):$(JUnitL)" $(TestSrc)

# Cleaning
clean:
	rm -rf $(OutDir)
