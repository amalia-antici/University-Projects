#pragma once
#include <QWidget>
#include <map>
#include <QString>
#include <qpushbutton.h>

class BreedChart : public QWidget
{
	Q_OBJECT
public:
	explicit BreedChart(QWidget* parent = nullptr);
	void setBreedData(std::map<QString, int>& data);

protected:
	void paintEvent(QPaintEvent* event) override;
private:
	std::map<QString, int> breedData;
	QPushButton* addButton;
};


