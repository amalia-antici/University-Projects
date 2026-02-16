#include "dog.h"
#include <vector>
#include "exceptions.h"

//Constructor for dog with given attributes
Dog::Dog(const int dogID, const std::string& breed, const std::string& name, const int age, const std::string& photograph)

{
	this->dogID = dogID;
	this->breed = breed;
	this->name = name;
	this->age = age;
	this->photograph = photograph;
}

//Constructor for dog with no given attributes
Dog::Dog()
{
	this->dogID = -1;
	this->breed = "";
	this->name = "";
	this->age = -1;
	this->photograph = "";
}
//Constructorof a dog with the attributes of anotehr dog (copy)
Dog::Dog(const Dog& d)
{
	this->dogID = d.dogID;
	this->breed = d.breed;
	this->age = d.age;
	this->name = d.name;
	this->photograph = d.photograph;
}
//Deconsructor 
Dog::~Dog()
{

}
//Setters for the atttributes
void Dog::setDogID(int dogID)
{
	this->dogID = dogID;
}

void Dog::setBreed(std::string breed)
{
	this->breed = breed;
}

void Dog::setName(std::string name)
{
	this->name = name;
}

void Dog::setAge(int age)
{
	this->age = age;
}
void Dog::setPhotograph(std::string photograph)
{
	this->photograph = photograph;
}

//Overloading operator == (return true when the id of 2 dogs are the same)
bool Dog::operator==(const Dog& dog)
{

	return this->dogID == dog.dogID;
}

//Overloading operator>> for reading a dog object
std::istream& operator>>(std::istream& is, Dog& d)
{
	std::string input;
	getline(is, input);
	std::vector<std::string> result = tokenize(input, ',');
	if (result.size() != 5)
	{
		is.setstate(std::ios::failbit); //set the fail state of the stream
		return is;
	}

	try {
		int id, age;
		id = atoi(result[0].c_str());
		age = atoi(result[3].c_str());

		d.setDogID(id);
		d.setBreed(result[1]);
		d.setName(result[2]);
		d.setAge(age);
		d.setPhotograph(result[4]);
	}
	catch (const std::exception&) {
		is.setstate(std::ios::failbit);
	}
	return is;
}

//Overloading operator << for printing a dog object 
std::ostream& operator<<(std::ostream& os, Dog& d)
{
	os << d.dogID << ',' << d.breed << ',' << d.name << ',' << d.age << ',' << d.photograph;
	return os;
}
