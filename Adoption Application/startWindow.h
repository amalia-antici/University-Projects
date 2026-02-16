#pragma once

#include <QDialog>
#include <QComboBox>
#include <QPushButton>
#include <QVBoxLayout>
#include <QLabel>

class StartupDialog : public QDialog {
    Q_OBJECT

public:
    explicit StartupDialog(QWidget* parent = nullptr);

    QString getFileType() const;
    QString getMode() const;

private:
    QComboBox* fileTypeComboBox;
    QComboBox* modeComboBox;
};
