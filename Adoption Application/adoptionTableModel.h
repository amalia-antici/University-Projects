#pragma once
#include <QAbstractTableModel>
#include <vector>
#include "Dog.h"

class AdoptionTableModel : public QAbstractTableModel {
    Q_OBJECT

private:
    std::vector<Dog> dogs;

public:
    AdoptionTableModel(const std::vector<Dog>& dogs, QObject* parent = nullptr);

    int rowCount(const QModelIndex& parent = QModelIndex()) const override;
    int columnCount(const QModelIndex& parent = QModelIndex()) const override;
    QVariant data(const QModelIndex& index, int role = Qt::DisplayRole) const override;
    QVariant headerData(int section, Qt::Orientation orientation, int role = Qt::DisplayRole) const override;
    void updateData(const std::vector<Dog>& newDogs);

};
