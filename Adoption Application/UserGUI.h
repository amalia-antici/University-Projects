#pragma once
#include "services.h"
#include <QWidget>
#include <QTableWidget>
#include <QPushButton>
#include <QVBoxLayout>
#include <QHBoxLayout>
#include <QLineEdit>
#include <QLabel>
#include "adoptionViewList.h"

class UserGUI : public QWidget {
	Q_OBJECT;
private:
	Services& services;
	QTableWidget* table;
	QPushButton* adopButton;
	QPushButton* filterButton;
	QPushButton* viewAdoptList;
	QPushButton* openApp;
	QLineEdit* breedInput;
	QLineEdit* ageInput;
	AdoptionListView* adoptionWindow = nullptr;
	void populateTable(const std::vector<Dog> dogs);

	int indexCrrDog=0;
	std::vector<Dog> allDogs;
	QPushButton* nextButton;
	QLabel* singleDogDisplay;
	QPushButton* addoptSingle;



public:
	UserGUI(Services& services, QWidget* parent = nullptr);

private slots:
	void showOneByOne();
	void handleFilter();
	void handleView();
	void handleViewApp();
	void showCurrentDog();
	void handleNextDog();
	void handleAdoptDog();
signals:
	void updateAdoptList();
};

