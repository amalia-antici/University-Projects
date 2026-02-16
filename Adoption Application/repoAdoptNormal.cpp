#include "repoAdoptNormal.h"
#include <fstream>
#include <iostream>
#include "exceptions.h"

RepoAdoptNormal::RepoAdoptNormal(std::string filePath)
{
	this->filepath = filePath;
}

void RepoAdoptNormal::loadFromTextFile()
{
	std::ifstream is(this->filepath);
	if (is.is_open() == false)
		throw FileException("File could not be opened for loading data! File: " + filepath);
	Dog dog;
	while (is >> dog)
	{
		adoptionList.push_back(dog);
	}
	is.close();
}

void RepoAdoptNormal::saveToTextFile()
{
	std::ofstream os(this->filepath);
	if (os.is_open() == false)
		throw FileException("File could not be opened for saving data! File: " + filepath);
	for (auto& el : adoptionList)
	{
		os << el;
		os << '\n';
	}
	os.close();
}

std::vector<Dog> RepoAdoptNormal::getAdoptionList()
{
	return adoptionList;
}

int RepoAdoptNormal::getAdoptionListSize()
{
	return adoptionList.size();
}

std::string RepoAdoptNormal::getFilePath()
{
	return this->filepath;
}

void RepoAdoptNormal::addDogAdoption(const Dog& dog)
{
	adoptionList.push_back(dog);
	saveToTextFile();
}

void RepoAdoptNormal::viewFromWhat()
{
	//pass
}

