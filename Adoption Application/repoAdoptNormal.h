#pragma once
#include <vector>
#include <string>
#include <sstream>
#include "dog.h"

class RepoAdoptNormal {
protected:
	std::vector<Dog> adoptionList;
	std::string filepath;

public:
	RepoAdoptNormal(std::string filePath);
	virtual ~RepoAdoptNormal() = default;
	void loadFromTextFile();
	virtual void saveToTextFile();
	std::vector<Dog> getAdoptionList();
	int getAdoptionListSize();
	std::string getFilePath();
	virtual void addDogAdoption(const Dog& dog);
	virtual void viewFromWhat();
};

