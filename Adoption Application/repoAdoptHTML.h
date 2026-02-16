#pragma once
#include "repoAdoptNormal.h"
#include "dog.h"
#include <fstream>
#include <string>


class RepoAdoptHTML :public RepoAdoptNormal {
public:
	RepoAdoptHTML(std::string filepath) : RepoAdoptNormal(filepath) {};
	void addDogAdoption(const Dog& dog) override;
	void saveToTextFile() override;
	void viewFromWhat() override;
};
