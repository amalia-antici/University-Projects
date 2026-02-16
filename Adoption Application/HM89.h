#pragma once

#include <QtWidgets/QMainWindow>
#include "ui_HM89.h"

class HM89 : public QMainWindow
{
    Q_OBJECT

public:
    HM89(QWidget *parent = nullptr);
    ~HM89();

private:
    Ui::HM89Class ui;
};
