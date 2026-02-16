#include "repository.h"
#include <algorithm>
#include <fstream>
#include "exceptions.h"

//Constructor for Repository
Repository::Repository(std::string filePath)
{
	this->filePath = filePath;
	loadFromFile();
}

//Function to add a new dog, if it does not already exist 
void Repository::addDog(const Dog& dog)
{
	auto it = std::find_if(dogs.begin(), dogs.end(), [&](const Dog& d) {return dog.getDogID() == d.getDogID(); });
	if (it != dogs.end())
	{
		throw RepositoryException("Dog with given ID already exists!");
	}
	dogs.push_back(dog);
	saveToFile();
}
//Removing a dog 
void Repository::removeDog(const Dog& dog)
{
	auto it = std::remove_if(dogs.begin(), dogs.end(), [&](const Dog& d) {return dog.getDogID() == d.getDogID(); });
	if (it != dogs.end())
	{
		dogs.erase(it, dogs.end());
		saveToFile();
	}
	else
	{
		throw RepositoryException("Dog with given ID does not exist!");
	}
}
//Update the data of a dog
void Repository::updateDog(const Dog& dog)
{
	auto it = std::find_if(dogs.begin(), dogs.end(), [&](const Dog& d) {return dog.getDogID() == d.getDogID(); });
	if (it != dogs.end())
	{
		*it = dog;
		saveToFile();
	}
	else
	{
		throw RepositoryException("Dog with given ID does not exist!");
	}
}

//Finding and returning by referance a dog object by its id 
int Repository::findDogById(const int id, Dog& dogFound)
{
	auto it = std::find_if(dogs.begin(), dogs.end(), [&](const Dog& d) {return id == d.getDogID(); });
	if (it != dogs.end())
	{
		dogFound = *it;
		return 1;
	}
	return 0;
}

//returning all the data from repo
std::vector<Dog> Repository::getAllDogs() const
{
	return dogs;
}

//Loading data from file 
void Repository::loadFromFile()
{
	std::ifstream is(this->filePath);
	if (is.is_open() == false)
	{
		throw FileException("File could not be opened for loading! File name: " + filePath);
	}
	dogs.clear();
	Dog dog;
	while (is >> dog)
	{
		addDog(dog);
	}
	is.close();
}

//Saving data to the file 
void Repository::saveToFile()
{
	std::ofstream os(this->filePath);
	if (os.is_open() == false)
	{
		throw FileException("File could not be opened for saving! File name: " + filePath);
	}
	for (auto& el : dogs)
	{
		os << el;
		os << '\n';
	}
	os.close();
}
//Get the size of the repository
int Repository::getRepoSize()
{
	return dogs.size();
}

