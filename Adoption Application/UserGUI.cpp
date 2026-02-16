#include "UserGUI.h"
#include <QMessageBox>
//populating the table with the dogs needed 
void UserGUI::populateTable(const std::vector<Dog> dogs)
{
	table->setRowCount(0);
	for (const auto& el : dogs)
	{
		int row = table->rowCount();
		table->insertRow(row);

		table->setItem(row, 0, new QTableWidgetItem(QString::number(el.getDogID())));
		table->setItem(row, 1, new QTableWidgetItem(QString::fromStdString(el.getBreed())));
		table->setItem(row, 2, new QTableWidgetItem(QString::fromStdString(el.getName())));
		table->setItem(row, 3, new QTableWidgetItem(QString::number(el.getAge())));
		table->setItem(row, 4, new QTableWidgetItem(QString::fromStdString(el.getPhotograph())));
	}
}

UserGUI::UserGUI(Services& services, QWidget* parent) : QWidget(parent), services(services)
{
	QVBoxLayout* mainLayout = new QVBoxLayout(this);
	this->resize(900, 600);

	//table for displaing dogs 
	table = new QTableWidget(this);
	table->setColumnCount(5);
	table->setHorizontalHeaderLabels({ "ID", "Breed", "Name", "Age", "Photograph" });
	table->setColumnWidth(4, 500);
	

	//add table to main layout
	mainLayout->addWidget(table);

	//Layout for filtering 
	QHBoxLayout* filter = new QHBoxLayout();
	breedInput = new QLineEdit();
	ageInput = new QLineEdit();

	filter->addWidget(new QLabel("Breed: "));
	filter->addWidget(breedInput);
	filter->addWidget(new QLabel("Age: "));
	filter->addWidget(ageInput);

	//add filter layout to main 
	mainLayout->addLayout(filter);

	//Box for buttons 
	QHBoxLayout* buttons = new QHBoxLayout();
	adopButton = new QPushButton("Show one by one");
	filterButton = new QPushButton("Filter dogs and adopt");
	viewAdoptList = new QPushButton("View adoption list");
	openApp = new QPushButton("Open in default application");

	buttons->addWidget(adopButton);
	buttons->addWidget(filterButton);
	buttons->addWidget(viewAdoptList);
	buttons->addWidget(openApp);

	//add buttons to main layout
	mainLayout->addLayout(buttons);

	//make conections between buttons and clicks 
	connect(adopButton, &QPushButton::clicked, this, &UserGUI::showOneByOne);
	connect(filterButton, &QPushButton::clicked, this, &UserGUI:: handleFilter);
	connect(viewAdoptList, &QPushButton::clicked, this, &UserGUI::handleView);
	connect(openApp, &QPushButton::clicked, this, &UserGUI::handleViewApp);

	QHBoxLayout* singleDogLayout = new QHBoxLayout();

	//Buttons for adopting a dog or go to the next one 
	nextButton = new QPushButton("Next");
	addoptSingle = new QPushButton("Adopt this dog");

	singleDogLayout->addWidget(nextButton);
	singleDogLayout->addWidget(addoptSingle);

	mainLayout->addLayout(singleDogLayout);

	//make connections between buttons and functionalities
	connect(nextButton, &QPushButton::clicked, this, &UserGUI::handleNextDog);
	connect(addoptSingle, &QPushButton::clicked, this, &UserGUI::handleAdoptDog);

}


void UserGUI::handleFilter()
{
	std::string breed = breedInput->text().toStdString();
	bool ageOk;
	int age = ageInput->text().toInt(&ageOk);
	if (ageInput->text().isEmpty())
	{
		QMessageBox::information(this, "Info", "Age must be filled!");
		return;
	}
	if (!ageOk || age < 0)
	{
		QMessageBox::warning(this, "Error", "Age must be a positive integer!");
		return;
	}

	std::vector<Dog> filtered;
	services.filterByBreedAndAge(breed, age, filtered);

	if (filtered.empty()) {
		QMessageBox::information(this, "Info", "No dogs with given attributes!");
		return;
	}

	allDogs = filtered;
	indexCrrDog = 0;
	showCurrentDog();
}


void UserGUI::handleView()
{
	std::vector<Dog> allDogs = services.getAdoptionList();
	if (allDogs.empty()) {
		QMessageBox::information(this, "Info", "No dogs in the adoption list!");
		return;
	}

	if (adoptionWindow != nullptr) 
	{
		adoptionWindow->close();
		delete adoptionWindow;
	}

	adoptionWindow = new AdoptionListView(allDogs, services);
	adoptionWindow->setAttribute(Qt::WA_DeleteOnClose);  
	connect(this, &UserGUI::updateAdoptList ,adoptionWindow, &AdoptionListView::refreshTable);
	adoptionWindow->show();

}

void UserGUI::handleViewApp()
{
	try {
		services.viewFromWhatSer();
		QMessageBox::information(this, "OK!", "Adoption list opened in specific application!");
	}
	catch (std::exception& e)
	{
		QMessageBox::warning(this, "Error", e.what());
	}
}

//showing the dog with the current index in the table 
void UserGUI::showCurrentDog()
{
	table->setRowCount(0);

	if (allDogs.empty()) {
		QMessageBox::information(this, "Info", "No dogs available!");
		return;
	}

	if (indexCrrDog >= allDogs.size())
		indexCrrDog = 0;

	const Dog& dog = allDogs[indexCrrDog];
	table->insertRow(0);
	table->setItem(0, 0, new QTableWidgetItem(QString::number(dog.getDogID())));
	table->setItem(0, 1, new QTableWidgetItem(QString::fromStdString(dog.getBreed())));
	table->setItem(0, 2, new QTableWidgetItem(QString::fromStdString(dog.getName())));
	table->setItem(0, 3, new QTableWidgetItem(QString::number(dog.getAge())));
	table->setItem(0, 4, new QTableWidgetItem(QString::fromStdString(dog.getPhotograph())));
	services.openPhoto(dog);
}

//Change the index of the dog to the one and call show dog to populate the table 
void UserGUI::handleNextDog()
{

	if (allDogs.empty())
	{
		return;
	}
	indexCrrDog = (indexCrrDog + 1) % allDogs.size();
	showCurrentDog();
}

//Adopt the current dog shown in the table 
void UserGUI::handleAdoptDog()
{
	if (allDogs.empty())
	{
		return;
	}
	try {
		Dog dog = allDogs[indexCrrDog];
		services.adoptDog(dog);
		emit updateAdoptList();
		QMessageBox::information(this, "Info", "You adopted this dog!");
		allDogs.erase(allDogs.begin() + indexCrrDog);
		if (indexCrrDog >= allDogs.size())
		{
			indexCrrDog = 0;
		}
		showCurrentDog();

	}
	catch (std::exception& e)
	{
		QMessageBox::warning(this, "Error", e.what());
	}


	//emit updateAdoptList();
}

//Showing one by one the dogs in the table 
void UserGUI::showOneByOne() {
	allDogs = services.getAllDogs();
	indexCrrDog = 0;
	if (allDogs.empty()) {
		QMessageBox::information(this, "Info", "No dogs available!");
	}
	else {
		showCurrentDog();
	}
}
