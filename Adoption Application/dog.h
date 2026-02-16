#pragma once
#include <string>
#include <iostream>
#include <ostream>
#include "utilities.h"

class Dog
{

private:
	int dogID;
	std::string breed;
	std::string name;
	int age;
	std::string photograph;

public:
	//Constructor with attribites given 
	Dog(const int dogID,
		const std::string& breed,
		const std::string& name,
		const int age,
		const std::string& photograph);
	//Constructor with empty arguments
	Dog();

	//Constructor with an object already defined 
	Dog(const Dog& d);

	//Deconstructor
	~Dog();

	//Getters for all the atribues 
	int getDogID() const { return this->dogID; };
	std::string getBreed() const { return this->breed; };
	std::string getName() const { return this->name; };
	int getAge() const { return this->age; };
	std::string getPhotograph() const { return this->photograph; };

	//Setters for all the atributes 
	void setDogID(int dogID);
	void setBreed(std::string breed);
	void setName(std::string name);
	void setAge(int age);
	void setPhotograph(std::string photograph);

	//Overload the == operator 
	bool operator==(const Dog& dog);
	friend std::istream& operator >> (std::istream& is, Dog& d);
	friend std::ostream& operator << (std::ostream& os, Dog& d);

};



