#include "services.h"
#include <stdexcept>
#include <algorithm>
#include "exceptions.h"
#include <iterator>

//Add a dog to the data repository 
void Services::addDog(const Dog& dog)
{
	repo.addDog(dog);
	undoStack.push_back(std::make_unique<ActionAdd>(repo, dog));
	redoStack.clear();
}

void Services::openPhoto(const Dog& dog)
{
	std::string command = "start \"\" \"" + dog.getPhotograph() + "\"";
	system(command.c_str());
}
void Services::undo()
{
	if (undoStack.empty())
	{
		throw std::exception("No more undos to do!");
	}
	auto action = std::move(undoStack.back());
	undoStack.pop_back();
	action->executeUndo();
	redoStack.push_back(std::move(action));
}

void Services::redo()
{
	if (redoStack.empty())
	{
		throw std::exception("No more redos to do!");
	}
	auto action = std::move(redoStack.back());
	redoStack.pop_back();
	action->executeRedo();
	undoStack.push_back(std::move(action));
}

//Remove a dog from the data repository 
void Services::removeDog(int id)
{
	Dog dogToRemove;
	if (repo.findDogById(id, dogToRemove) == 0)
	{
		throw RepositoryException("Could not find dog with given ID\n");
	}
	repo.removeDog(dogToRemove);
	undoStack.push_back(std::make_unique<ActionRemove>(repo, dogToRemove));
	redoStack.clear();
}

//Update a dog from the data repository 
void Services::updateDog(int id, const std::string& breed, const std::string& name, int age, const std::string& photograph)
{
	Dog dogToUpdate;
	if (repo.findDogById(id, dogToUpdate) == 0)
	{
		throw RepositoryException("Could not find dog with given ID\n");
	}
	Dog updated(id, breed, name, age, photograph);
	repo.updateDog(updated);
	undoStack.push_back(std::make_unique<ActionUpdate>(repo, dogToUpdate, updated));
	redoStack.clear();
}

//Find a dog by its id in data repository 
Dog Services::findDogById(int id)
{
	Dog dog;
	if (repo.findDogById(id, dog) == 0) {
		throw RepositoryException("Dog with given ID not found");
	}
	return dog;
}

//Get all data from repository 
std::vector<Dog> Services::getAllDogs() const
{
	return repo.getAllDogs();
}

//Adopt a dog (add it to the adoption repo, remove from the data repo) 
void Services::adoptDog(const Dog& dog)
{
	repoAdopt.addDogAdoption(dog);
	repo.removeDog(dog);
}

//Filter dogs by breed and age 
int Services::filterByBreedAndAge(const std::string breed, const int age, std::vector<Dog>& result)
{
	std::vector<Dog> allDogs = repo.getAllDogs();
	if (breed.empty())
	{
		std::copy_if(allDogs.begin(), allDogs.end(), std::back_inserter(result), [&](const Dog& dog) { return dog.getAge() <= age; });
	}
	else
	{
		std::copy_if(allDogs.begin(), allDogs.end(), std::back_inserter(result), [&](const Dog& dog) { return dog.getAge() <= age && dog.getBreed() == breed; });
	}
	return result.size();
}

//Get the whole adoption list 
std::vector<Dog> Services::getAdoptionList()
{
	return repoAdopt.getAdoptionList();
}
//Function to see the adoption list in aplication 
void Services::viewFromWhatSer()
{
	repoAdopt.viewFromWhat();
}

