#pragma once
#include "dog.h"
#include "repository.h"

class Action {
public:
	virtual void executeUndo()=0;
	virtual void executeRedo()=0;
	virtual ~Action()=default;
};

class ActionAdd : public Action {
private:
	Dog addedDog;
	Repository& repo;
public:
	ActionAdd(Repository& repo, const Dog& addedDog) : repo(repo), addedDog(addedDog) {};
	void executeUndo() override {	
		repo.removeDog(addedDog);
	}
	void executeRedo() override {
		repo.addDog(addedDog);
	}
};

class ActionRemove : public Action {
private:
	Dog removedDog;
	Repository& repo;

public:
	ActionRemove(Repository& repo, const Dog& removedDog) : repo(repo), removedDog(removedDog) {};
	void executeUndo() override {
		repo.addDog(removedDog);
	}
	void executeRedo() override {
		repo.removeDog(removedDog);
	}
};

class ActionUpdate : public Action {
private:
	Dog oldDog;
	Dog newDog;
	Repository& repo;
public:
	ActionUpdate(Repository& repo, const Dog& oldDog, const Dog& newDog) : repo(repo), oldDog(oldDog), newDog(newDog) {};
	void executeUndo() override {
		repo.updateDog(oldDog);
	}
	void executeRedo() override {
		repo.updateDog(newDog);
	}
};