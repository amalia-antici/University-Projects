#pragma once
#include "services.h"
#include "AdminGUI.h"

class UI {
private:
	Services& dogServices;
	void showAdminMenu();
	void addUI();
	void deleteUI();
	void updateUI();
	void showAllUI();
	void showPhoto(Dog& dog);
	void showUIMenu();
	void showAdoptionList();
	void filterByBreedAndAge();
	void showDogs1by1();
	void openFile();

public:
	UI(Services& services);
	void start();


};

