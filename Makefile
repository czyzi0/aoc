Y := $(shell date +%Y)

ifdef D

.PHONY: $(Y)/$(D)

SAMPLES = $(Y)/$(D)/sample*.txt
INPUTS = $(Y)/$(D)/input*.txt

all: $(Y)/$(D)

2026/$(D): $(Y)/$(D)/main.kt $(SAMPLES) $(INPUTS)
	@kotlinc $(Y)/$(D)/main.kt -include-runtime -d $(Y)/$(D)/main.jar
	@java -jar $(Y)/$(D)/main.jar $(SAMPLES) $(INPUTS)
	@rm $(Y)/$(D)/main.jar

2025/$(D): $(Y)/$(D)/main.c $(SAMPLES) $(INPUTS)
	@gcc -o $(Y)/$(D)/main $(Y)/$(D)/main.c -lm -Wall -Wextra -Werror
	@./$(Y)/$(D)/main $(SAMPLES) $(INPUTS)
	@rm $(Y)/$(D)/main

2024/$(D): $(Y)/$(D)/main.lua $(SAMPLES) $(INPUTS)
	@lua $(Y)/$(D)/main.lua $(SAMPLES) $(INPUTS)

2023/$(D): $(Y)/$(D)/main.py $(SAMPLES) $(INPUTS)
	@python3 $(Y)/$(D)/main.py $(SAMPLES) $(INPUTS)

2022/$(D): $(Y)/$(D)/main.js $(SAMPLES) $(INPUTS)
	@node $(Y)/$(D)/main.js $(SAMPLES) $(INPUTS)

endif
