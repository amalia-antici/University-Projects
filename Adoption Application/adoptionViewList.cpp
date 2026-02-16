#include "adoptionViewList.h"
#include <QVBoxLayout>
#include <QHeaderView>

AdoptionListView::AdoptionListView(const std::vector<Dog>& adoptionList, Services& serv, QWidget* parent)
    : QWidget(parent) , serv(serv){
    setWindowTitle("Adoption List");
    resize(900, 600);

    model = new AdoptionTableModel(adoptionList, this);
    tableView = new QTableView(this);
    tableView->setModel(model);
    tableView->setSelectionBehavior(QAbstractItemView::SelectRows);
    tableView->horizontalHeader()->setSectionResizeMode(QHeaderView::Stretch);
    tableView->setEditTriggers(QAbstractItemView::NoEditTriggers);

    QVBoxLayout* layout = new QVBoxLayout(this);
    layout->addWidget(tableView);
}


void AdoptionListView :: refreshTable()
{
    std::vector<Dog> updatedList = serv.getAdoptionList();
    model->updateData(updatedList);
}
