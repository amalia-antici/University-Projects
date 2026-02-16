#include "adoptionTableModel.h"

AdoptionTableModel::AdoptionTableModel(const std::vector<Dog>& dogs, QObject* parent)
    : QAbstractTableModel(parent), dogs(dogs) 
{
}

int AdoptionTableModel::rowCount(const QModelIndex&) const
{
    return dogs.size();
}

int AdoptionTableModel::columnCount(const QModelIndex&) const 
{
    return 5;
}

QVariant AdoptionTableModel::data(const QModelIndex& index, int role) const 
{
    if (!index.isValid() || role != Qt::DisplayRole)
        return QVariant();

    const Dog& dog = dogs[index.row()];
    switch (index.column()) {
    case 0: return dog.getDogID();
    case 1: return QString::fromStdString(dog.getBreed());
    case 2: return QString::fromStdString(dog.getName());
    case 3: return dog.getAge();
    case 4: return QString::fromStdString(dog.getPhotograph());
    default: return QVariant();
    }
}

QVariant AdoptionTableModel::headerData(int section, Qt::Orientation orientation, int role) const
{
    if (role != Qt::DisplayRole)
        return QVariant();

    if (orientation == Qt::Horizontal) 
    {
        switch (section) {
        case 0: return "ID";
        case 1: return "Breed";
        case 2: return "Name";
        case 3: return "Age";
        case 4: return "Photograph";
        }
    }

    return QVariant();
}

void AdoptionTableModel::updateData(const std::vector<Dog>& newDogs)
{
    beginResetModel();
    dogs = newDogs;
    endResetModel();
}
