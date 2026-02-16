#include "startWindow.h"

StartupDialog::StartupDialog(QWidget* parent) : QDialog(parent) {
    QVBoxLayout* layout = new QVBoxLayout(this);

    //Selecting the type of file for the adoption list via a combo box 
    layout->addWidget(new QLabel("Select adoption list file type:"));
    fileTypeComboBox = new QComboBox();
    fileTypeComboBox->addItems({ "HTML", "CSV" });
    layout->addWidget(fileTypeComboBox);

    //Selecting mode (admin/user) via a combo box 
    layout->addWidget(new QLabel("Select mode:"));
    modeComboBox = new QComboBox();
    modeComboBox->addItems({ "Admin", "User" });
    layout->addWidget(modeComboBox);

    //Start the program with the inputs given 
    QPushButton* okButton = new QPushButton("Start");
    layout->addWidget(okButton);

    connect(okButton, &QPushButton::clicked, this, &StartupDialog::accept);
}

//function to be used in main for getting the file type for adoption list 
QString StartupDialog::getFileType() const {
    return fileTypeComboBox->currentText();
}

//function to be used in main for getting the mode (admin/user)
QString StartupDialog::getMode() const {
    return modeComboBox->currentText();
}
