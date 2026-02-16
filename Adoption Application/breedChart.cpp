#include "breedChart.h"
#include <QPainter>
#include <QFont>
#include <qpushbutton.h>
#include <QBrush>
#include <QVBoxLayout>

BreedChart::BreedChart(QWidget* parent) : QWidget(parent) 
{
}

void BreedChart::setBreedData(std::map<QString, int>& data)
{
	breedData = data;
	update();
}
void BreedChart::paintEvent(QPaintEvent* event)
{
	QPainter painter(this);
	painter.setRenderHint(QPainter::Antialiasing);
	painter.setPen(Qt::white);
	painter.setFont(QFont("Times New Roman", 12));

	if (breedData.empty())
	{
		return;
	}

	int barWidth = 40;
	int space = 40;
	int leftMarging = 50;
	int bottomMarging = 50;
	int topMarging = 20;
	int maxHeight = height() - bottomMarging - topMarging;

	//find the max so the scales can be computed 
	int max = 0;
	for (const auto& pair : breedData)
	{
		if (pair.second > max)
			max = pair.second;
	}

	//computing the scales and generate the 
	int goOn = leftMarging;

	for (const auto& pair : breedData)
	{
		int barHeight = static_cast<int>((double(pair.second) / max) * maxHeight);
		QRect bar(goOn, height() - barHeight - bottomMarging, barWidth, barHeight);

		painter.setBrush(QColor(100, 150, 255));
		painter.drawRect(bar);
		painter.drawText(goOn, height() - bottomMarging + 15, pair.first);
		painter.drawText(goOn, height() - bottomMarging - barHeight - 5, QString::number(pair.second));

		goOn += barWidth + space;
	}
}


