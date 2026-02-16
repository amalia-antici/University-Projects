#include "AdminGUI.h"
#include <QMessageBox>

AdminGUI::AdminGUI(Services& services, QWidget* parent)
    : QWidget(parent), services(services) {
    QVBoxLayout* mainLayout = new QVBoxLayout(this); //the main window 

    //Table for displaying dogs
    tableWidget = new QTableWidget(this);
    tableWidget->setColumnCount(5); //5 columns for the attributes
    tableWidget->setHorizontalHeaderLabels({ "ID", "Breed", "Name", "Age", "Photo" }); //setting labels of the attributes 
    tableWidget->setColumnWidth(4, 500); //column for photo larger because the links are long 

    mainLayout->addWidget(tableWidget); //add the widget to the main window 

    //Populate the table with data from the file
    populateTableFromFile();

    //Add the drawing of the statistics 
    chart = new BreedChart();
    mainLayout->addWidget(chart); 
    updateBreedChart(); 
    chart->setMinimumHeight(200);


    //Form inputs for dog data; using a horizontal layout
    QHBoxLayout* formLayout = new QHBoxLayout(); 
    idInput = new QLineEdit();
    breedInput = new QLineEdit();
    nameInput = new QLineEdit();
    ageInput = new QLineEdit();
    photoInput = new QLineEdit();

    formLayout->addWidget(new QLabel("ID:"));
    formLayout->addWidget(idInput);
    formLayout->addWidget(new QLabel("Breed:"));
    formLayout->addWidget(breedInput);
    formLayout->addWidget(new QLabel("Name:"));
    formLayout->addWidget(nameInput);
    formLayout->addWidget(new QLabel("Age:"));
    formLayout->addWidget(ageInput);
    formLayout->addWidget(new QLabel("Photo:"));
    formLayout->addWidget(photoInput);

    mainLayout->addLayout(formLayout);

    //creating a horizontal box to display the buttons 
    QHBoxLayout* buttonLayout = new QHBoxLayout();
    addButton = new QPushButton("Add Dog");
    updateButton = new QPushButton("Update Dog");
    deleteButton = new QPushButton("Delete Dog");
    undo = new QPushButton("Undo");
    redo = new QPushButton("Redo");

    buttonLayout->addWidget(addButton);
    buttonLayout->addWidget(updateButton);
    buttonLayout->addWidget(deleteButton);
    buttonLayout->addWidget(undo);
    buttonLayout->addWidget(redo);


    mainLayout->addLayout(buttonLayout);

    //Connect buttons to their respective slots
    connect(addButton, &QPushButton::clicked, this, &AdminGUI::handleAddDog);
    connect(updateButton, &QPushButton::clicked, this, &AdminGUI::handleUpdateDog);
    connect(deleteButton, &QPushButton::clicked, this, &AdminGUI::handleDeleteDog);
    connect(undo, &QPushButton::clicked, this, &AdminGUI::handleUndo);
    connect(redo, &QPushButton::clicked, this, &AdminGUI::handleRedo);

    undoShortcut = new QShortcut(QKeySequence(Qt::CTRL | Qt::Key_Z), this);
    connect(undoShortcut, &QShortcut::activated, this, &AdminGUI::handleUndo);

    redoShortcut = new QShortcut(QKeySequence(Qt::CTRL | Qt::Key_Y), this);
    connect(redoShortcut, &QShortcut::activated, this, &AdminGUI::handleRedo);

}

//Populate data from text file 
void AdminGUI::populateTableFromFile() {
    try {
        services.getAllDogs(); //Ensure data is loaded from the file in the repository.
        tableWidget->setRowCount(0); //Clear previous rows

        auto dogs = services.getAllDogs();
        for (const auto& dog : dogs) {
            int row = tableWidget->rowCount();
            tableWidget->insertRow(row);

            tableWidget->setItem(row, 0, new QTableWidgetItem(QString::number(dog.getDogID())));
            tableWidget->setItem(row, 1, new QTableWidgetItem(QString::fromStdString(dog.getBreed())));
            tableWidget->setItem(row, 2, new QTableWidgetItem(QString::fromStdString(dog.getName())));
            tableWidget->setItem(row, 3, new QTableWidgetItem(QString::number(dog.getAge())));
            tableWidget->setItem(row, 4, new QTableWidgetItem(QString::fromStdString(dog.getPhotograph())));
        }
    }
    catch (std::exception& e) {
        QMessageBox::warning(this, "Error", e.what());
    }
}

void AdminGUI::handleAddDog() {
    if (idInput->text().isEmpty() || breedInput->text().isEmpty() ||
        nameInput->text().isEmpty() || ageInput->text().isEmpty() ||
        photoInput->text().isEmpty()) 
    {
        QMessageBox::warning(this, "Input Error", "All fields must be filled out!");
        return;
    }
    bool idOk, ageOk;
    int id = idInput->text().toInt(&idOk);
    int age = ageInput->text().toInt(&ageOk);

    if (!idOk || !ageOk) {
        QMessageBox::warning(this, "Input Error", "ID and Age must be valid integers!");
        return;
    }
    if (age < 0 || id < 0)
    {
        QMessageBox::warning(this, "Input Error", "ID and age must be positive integers!");
        return;
    }
    try {
        int id = idInput->text().toInt();
        std::string breed = breedInput->text().toStdString();
        std::string name = nameInput->text().toStdString();
        int age = ageInput->text().toInt();
        std::string photo = photoInput->text().toStdString();

        services.addDog(Dog(id, breed, name, age, photo));
        populateTableFromFile();
        updateBreedChart();
        QMessageBox::information(this, "Success", "Dog added successfully!");
    }
    catch (std::exception& e) {
        QMessageBox::warning(this, "Error", e.what());
    }
}


void AdminGUI::handleUpdateDog() {
    try {
        if (idInput->text().isEmpty()) {
            QMessageBox::warning(this, "Input Error", "ID must be filled to update a dog.");
            return;
        }
        int id = idInput->text().toInt();
        Dog currentDog = services.findDogById(id);

        std::string breed, name, photo;
        int age;
        if ( breedInput->text().isEmpty())
        {
            breed = currentDog.getBreed();
        }
        else
            breed= breedInput->text().toStdString();

        if (nameInput->text().isEmpty())
        {
            name = currentDog.getName();
        }
        else
            name = nameInput->text().toStdString();
        if (ageInput->text().isEmpty())
        {
            age = currentDog.getAge();
        }
        else
            age = ageInput->text().toInt();
        
        if (photoInput->text().isEmpty())
        {
            photo = currentDog.getPhotograph();
        }
        else
            photo = photoInput->text().toStdString();
     
        services.updateDog(id, breed, name, age, photo);
        populateTableFromFile();
        //updateBreedChart();
        QMessageBox::information(this, "Success", "Dog updated successfully!");
    }
    catch (std::exception& e) {
        QMessageBox::warning(this, "Error", e.what());
    }
}

void AdminGUI::handleDeleteDog() {

    try {
        if (idInput->text().isEmpty()) {
            QMessageBox::warning(this, "Input Error", "ID must be filled to delete a dog.");
            return;
        }
        int id = idInput->text().toInt();
        services.removeDog(id);
        populateTableFromFile();
        //updateBreedChart();
        QMessageBox::information(this, "Success", "Dog deleted successfully!");
    }
    catch (std::exception& e) {
        QMessageBox::warning(this, "Error", e.what());
    }
}


void AdminGUI::updateBreedChart() {
    std::map<QString, int> breedMap;
    for (const auto& dog : services.getAllDogs()) {
        QString breed = QString::fromStdString(dog.getBreed());
        breedMap[breed]++;
    }
    chart->setBreedData(breedMap);
}

void AdminGUI::handleUndo()
{
    try {
        services.undo();
        populateTableFromFile();
        QMessageBox::information(this, "Info", "Undo done!");
    }
    catch (std::exception& e)
    {
        QMessageBox::warning(this, "Warning", "No more undos to do!");
    }
}

void AdminGUI::handleRedo()
{
    try {
        services.redo();
        populateTableFromFile();
        QMessageBox::information(this, "Info", "Redo done!");
    }
    catch (std::exception& e)
    {
        QMessageBox::warning(this, "Warning", "No more redos to do!");
    }
}
