#pragma once
#include "repoAdoptNormal.h"
#include "dog.h"
#include <fstream>
#include <string>

class RepoAdoptCSV : public RepoAdoptNormal {

public:
	RepoAdoptCSV(std::string filepath) : RepoAdoptNormal(filepath) {};
	void viewFromWhat() override;
};