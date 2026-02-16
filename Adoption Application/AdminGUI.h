#pragma once

#include <QWidget>
#include <QTableWidget>
#include <QPushButton>
#include <QVBoxLayout>
#include <QHBoxLayout>
#include <QLineEdit>
#include <QLabel>
#include "services.h"
#include "breedChart.h"
#include <qshortcut.h>
#include <QKeySequence>
#include <qobject.h>


class AdminGUI : public QWidget {
    Q_OBJECT

private:
    Services& services;
    QTableWidget* tableWidget;
    QPushButton* addButton;
    QPushButton* updateButton;
    QPushButton* deleteButton;
    QLineEdit* idInput;
    QLineEdit* breedInput;
    QLineEdit* nameInput;
    QLineEdit* ageInput;
    QLineEdit* photoInput;
    BreedChart* chart;
    QPushButton* undo;
    QPushButton* redo;
    QShortcut* undoShortcut;
    QShortcut* redoShortcut;

    void populateTableFromFile();

public:
    AdminGUI(Services& services, QWidget* parent = nullptr);

private slots:
    void handleAddDog();
    void handleUpdateDog();
    void handleDeleteDog();
    void updateBreedChart();
    void handleUndo();
    void handleRedo();
};
