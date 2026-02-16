#pragma once
#include "repository.h"
#include "repoAdoptNormal.h"
#include "repoAdoptHTML.h"
#include "repoAdoptCSV.h"
#include "dog.h"
#include <vector>
#include <memory>
#include <action.h>

class Services {
private:
	Repository& repo; // repository
	RepoAdoptNormal& repoAdopt; //repository for adoption 

	std::vector<std::unique_ptr<Action>> undoStack;
	std::vector<std::unique_ptr<Action>> redoStack;

public:
	Services(Repository& repo, RepoAdoptNormal& repoAdopt) : repo(repo), repoAdopt(repoAdopt) {};
	//int addDog(int id, const std::string& breed, const std::string& name, int age, const std::string& photograph);
	void addDog(const Dog& dog);
	void removeDog(int id);
	void updateDog(int id, const std::string& breed, const std::string& name, int age, const std::string& photograph);
	Dog findDogById(int id);
	std::vector<Dog> getAllDogs() const;
	void adoptDog(const Dog& dog);
	int filterByBreedAndAge(const std::string breed, const int age, std::vector<Dog>& result);
	std::vector<Dog> getAdoptionList();
	void viewFromWhatSer();
	void openPhoto(const Dog& dog);

	void undo();
	void redo();
};
