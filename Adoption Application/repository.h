#pragma once
#include "dog.h"
#include <vector>
#include "utilities.h"

class Repository {

private:
	std::vector<Dog> dogs; // STL vector with Dog objects
	std::string filePath;

public:
	//Operations to the STL vector: adding, removing, updating, finding by id
	Repository(std::string filePath);
	void addDog(const Dog& dog);
	void removeDog(const Dog& dog);
	void updateDog(const Dog& dog);
	int findDogById(const int id, Dog& dogFound);
	std::vector<Dog> getAllDogs() const;
	void loadFromFile();
	void saveToFile();
	int getRepoSize();
};
