#pragma once
#include <QWidget>
#include <QTableView>
#include "AdoptionTableModel.h"
#include "services.h"

class AdoptionListView : public QWidget {
    Q_OBJECT
    Services& serv;
public:
    AdoptionListView(const std::vector<Dog>& adoptionList, Services& serv, QWidget* parent = nullptr);
    void refreshTable();
private:
    QTableView* tableView;
    AdoptionTableModel* model;

private slots:
    //void refreshTable();
};
