#include "ui.h"
#include <iostream>
#include <cstring>
#include <cstdlib>
#include "exceptions.h"
#include<algorithm>
#include <cctype>
#include <QApplication>


using namespace std;

UI::UI(Services& dogServices) : dogServices(dogServices) {};

void UI::showPhoto(Dog& dog) {
	cout << "ID: " << dog.getDogID() << " " << "Breed: " << dog.getBreed() << " " << "Name : " << dog.getName() << " " << "Age : " << dog.getAge() << '\n';
	try {
		string photograph = dog.getPhotograph();
		string command = "start \"\" \"" + photograph + "\"";
		int result = system(command.c_str());
		if (result != 0)
		{
			throw ValidationException("Photo could not be opened!\n");
		}
	}
	catch (const ValidationException& e) {
		cout << "Validation error: " << e.what() << '\n';
	}
	catch (const std::exception& e)
	{
		cout << "Error: " << e.what() << '\n';
	}
}


void UI::showAdminMenu()
{
	cout << "Showing menu for admin:" << '\n';
	cout << "1. Add a new  dog." << '\n';
	cout << "2. Delete a dog" << '\n';
	cout << "3. Update a dog by its ID" << '\n';
	cout << "4. Show all the dogs." << '\n';
	cout << "5. Exit" << '\n';

}

void UI::addUI()
{
	cin.ignore();


	cout << "Enter the dog data (ID,Breed,Name,Age,Photograph URL,separated by commas): ";
	Dog dog;
	cin >> dog;
	try {
		if (cin.fail())
		{
			cin.clear();
			cin.ignore(std::numeric_limits<std::streamsize>::max(), '\n');
			cout << "Error: Invalid input format! Please enter all attributes separated by commas.\n";
			return;
		}

		if (dog.getDogID() <= 0)
		{
			throw ValidationException("Dog ID must be a positive integer!\n");
		}
		if (dog.getBreed().empty())
		{
			throw ValidationException("Breed can not be empty!\n");
		}
		if (dog.getName().empty())
		{
			throw ValidationException("Name can not be empty!\n");
		}
		if (dog.getAge() < 0)
		{
			throw ValidationException("Age must be at least 0!\n");
		}
		if (dog.getPhotograph().empty())
		{
			throw ValidationException("Photograph can not be empty!\n");
		}
		dogServices.addDog(dog);
		cout << "Dog added successfully!" << '\n';
	}
	catch (const ValidationException& e)
	{
		cout << "Validation error: " << e.what() << '\n';
	}
	catch (const RepositoryException& e)
	{
		cout << "Repository error: " << e.what() << '\n';
	}
	catch (const std::exception& e) {
		cout << "Error: " << e.what() << '\n';
	}

}

void UI::deleteUI()
{
	try {
		int id;
		cout << "Enter the ID of the dog you want to delete: ";
		if (!(cin >> id)) {
			cin.clear(); //clear error flag
			cin.ignore(std::numeric_limits<std::streamsize>::max(), '\n');
			throw ValidationException("Invalid input! ID must be an integer.");
		}
		if (id <= 0) {
			throw ValidationException("ID must be a positive integer!");
		}

		dogServices.removeDog(id);
		cout << "Dog deleted succesfully!" << '\n';
	}
	catch (const ValidationException& e) {
		cout << "Validation error: " << e.what() << '\n';
	}
	catch (const std::exception& e) {
		cout << "Error: " << e.what() << '\n';

	}
}

void UI::updateUI()
{
	int id, age;
	string breed, name, photo;
	try {
		cout << "Give the id of the dog you want to update: ";
		if (!(cin >> id)) {
			cin.clear(); //clear error flag
			cin.ignore(std::numeric_limits<std::streamsize>::max(), '\n');
			throw ValidationException("Invalid input! ID must be an integer.");
		}
		if (id <= 0) {
			throw ValidationException("ID must be a positive integer!");
		}
		cout << "Give the new breed of the dog: ";
		cin.ignore();
		getline(cin, breed);
		if (breed.empty())
			breed = dogServices.findDogById(id).getBreed();

		cout << "Give the new name of the dog: ";
		getline(cin, name);
		if (name.empty())
			name = dogServices.findDogById(id).getName();

		string ageInput;
		cout << "Give the new age of the dog: ";
		getline(cin, ageInput);
		if (ageInput.empty())
			age = dogServices.findDogById(id).getAge();
		else
		{
			if (!std::all_of(ageInput.begin(), ageInput.end(), ::isdigit))
			{
				throw ValidationException("Age must be a positive integer number(At least 0)!\n");
			}
			else
				age = stoi(ageInput);
		}
		cout << "Give the new photograph of the dog: ";
		getline(cin, photo);
		if (photo == "")
			photo = dogServices.findDogById(id).getPhotograph();

		dogServices.updateDog(id, breed, name, age, photo);
		cout << "Dog updated succesfully!" << '\n';

	}
	catch (const ValidationException& e)
	{
		cout << "Validation error: " << e.what() << '\n';
	}
	catch (const std::exception& e)
	{
		cout << "Error: " << e.what() << '\n';
	}

}

void UI::showAllUI()
{
	std::vector<Dog> dogs = dogServices.getAllDogs();
	if (dogs.size() == 0)
		cout << "No dogs!";
	else
	{
		for (int i = 0; i < dogs.size(); ++i)
		{
			cout << dogs[i];
			cout << '\n';

		}
	}
	cout << "Press any key to continue!" << '\n';
	cin.ignore();
	cin.get();

}

void UI::showUIMenu()
{
	cout << "Showing UI menu:" << '\n';
	cout << "1. View dogs 1 by 1 and chose to adopt" << '\n';
	cout << "2. Show dogs by a given breed and an age less than the one given" << '\n';
	cout << "3. Show adoption list" << '\n';
	cout << "4. View adoption list in browser for HTML and excel for CSV" << '\n';
	cout << "5. Exit" << '\n';

}

void UI::showAdoptionList()
{
	vector <Dog> dogs = dogServices.getAdoptionList();
	if (dogs.size() == 0)
	{
		cout << "No dogs in the adoption list!";
	}
	else
	{
		for (int i = 0; i < dogs.size(); i++)
		{
			cout << dogs[i] << '\n';
		}
	}
}

void UI::filterByBreedAndAge()
{
	try {
		string breed;
		int age;
		cout << "Enter the breed (leave empty for all breeds): ";
		cin.ignore();
		getline(cin, breed);
		cout << "Enter the maximum age: ";
		if (!(cin >> age)) {
			cin.clear();
			cin.ignore(std::numeric_limits<std::streamsize>::max(), '\n');
			throw ValidationException("Invalid input! Age must be an integer.");
		}
		if (age < 0)
		{
			throw ValidationException("Age must be at least 0!\n");
		}
		vector<Dog> result;
		int howMany;
		howMany = dogServices.filterByBreedAndAge(breed, age, result);
		if (howMany == 0)
		{
			cout << "No dogs with the given filters!" << '\n';
		}
		else
		{
			for (int i = 0; i < result.size(); i++)
			{
				showPhoto(result[i]);
				cout << '\n';
				cout << "1. Adopt this dog." << '\n';
				cout << "2. Go to the next dog." << '\n';
				cout << "3. Return to main menu." << '\n';
				int option;
				cout << "Give the option: ";
				cin >> option;
				if (option == 1)
				{
					try {
						dogServices.adoptDog(result[i]);
						cout << "Dog was adopted!" << '\n';
					}
					catch (std::exception& e)
					{
						cout << "Error: " << e.what() << '\n';
					}
				}
				else
					if (option == 2)
					{
						if (i == result.size() - 1)
							i = -1;
						continue;
					}
					else
					{
						break;
					}



			}

		}
	}
	catch (ValidationException& e)
	{
		cout << "Validation error: " << e.what() << '\n';
	}


}

void UI::showDogs1by1()
{
	vector<Dog> dogs = dogServices.getAllDogs();
	for (int i = 0; i < dogs.size(); i++)
	{
		showPhoto(dogs[i]);
		cout << '\n';
		cout << "1. Adopt this dog." << '\n';
		cout << "2. Go to the next dog." << '\n';
		cout << "3. Return to main menu." << '\n';
		int option;
		cout << "Give the option: ";
		cin >> option;
		if (option == 1)
		{
			try {
				dogServices.adoptDog(dogs[i]);
				cout << "Dog was adopted!" << '\n';
			}
			catch (std::exception& e)
			{
				cout << "Error: " << e.what() << '\n';
			}
		}
		else
			if (option == 2)
			{
				if (i == dogs.size() - 1)
					i = -1;
				continue;
			}
			else
			{
				break;
			}
	}
}

void UI::openFile()
{
	dogServices.viewFromWhatSer();
}

void UI::start()
{
		cout << "Select mode of using: " << '\n';
		cout << "1. Admin mode." << '\n';
		cout << "2. User mode." << '\n';
		cout << "3. Exit" << '\n';

		int mode;
		cout << "You chose mode: ";
		cin >> mode;

		if (mode == 1)
		{
			while (true)
			{
				showAdminMenu();
				int option;
				cout << "Give an option: ";
				cin >> option;
				if (option == 1)
				{
					addUI();
				}
				else
					if (option == 2)
					{
						deleteUI();
					}
					else
						if (option == 3)
						{
							updateUI();
						}
						else
							if (option == 4)
							{
								showAllUI();
							}
							else
								if (option == 5)
								{
									break;
								}
								else
								{
									cout << "Option not valid!";
								}
			}
		}
		else
			if (mode == 2)
			{
				while (true)
				{
					showUIMenu();
					int option;
					cout << "Give an option: ";
					cin >> option;
					if (option == 1)
					{
						showDogs1by1();
					}
					else
						if (option == 2)
						{
							filterByBreedAndAge();
						}
						else
							if (option == 3)
							{
								showAdoptionList();
							}
							else
								if (option == 4)
								{
									openFile();
								}
								else
									if (option == 5)
									{
										break;
									}

									else
									{
										cout << "Option not valid!" << '\n';
									}
				}
			}
			else
			{
				cout << "Mode not valid!\n";
			}
}