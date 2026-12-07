<p align="center">
  <img src="assets/banner.png" alt="CD Reload" width="100%">
</p>

# CD Reload

## Team

| GitHub | Name |
|--------|------|
| [hcr1s](https://github.com/hcr1s) | Banó Krisztián |
| [montrex-work](https://github.com/montrex-work) | Faragó Máté |
| [Qbyk388](https://github.com/Qbyk388) | Kubik Máté Levente |

## About

CD Reload is a console program written in Java that works like a small database for Game CDs.

It loads disks from a CSV file and lets you add, search, update and delete them, and view the cheapest, most expensive and average price.

## Usage

**Requirements:** Java 8 (JDK 8 for development). The project is configured for NetBeans 8.2.

Put `data.csv` in the same folder as the jar, then run:

```bash
java -jar CD_Reload.jar
```

Each line of `data.csv` has this format:

```
id,name,category,price,used,year
1,NeonOdyssey1,puzzle,6.99,true,1995
```

Main menu:

| Option | Action |
|--------|--------|
| 1 | Add a new disk |
| 2 | Search by ID, then update or delete it |
| 3 | Show the cheapest disk(s) |
| 4 | Show the most expensive disk(s) |
| 5 | Show the average price |
| 6 | List disks with filters |
| 7 | Exit |

## Build

Open the existing project in NetBeans 8.2 with JDK 8 first. NetBeans regenerates `build.xml`, `nbproject/build-impl.xml` and `nbproject/genfiles.properties` for the installed IDE version. Then use **Clean and Build** or run the following command:

```bash
ant clean jar
```

The jar is created in the `dist` folder.