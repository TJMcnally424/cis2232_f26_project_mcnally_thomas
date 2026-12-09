package ca.hccis.nhl.controllers;

import ca.hccis.nhl.dao.NHLPlayerDAO;
import ca.hccis.nhl.entity.ReportNHL;
import ca.hccis.nhl.jpa.entity.PlayerTrackerData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;

/**
 * Controller to administer reports of the project.
 *
 * @author BJM
 * @since 20251009
 */
@Controller
@RequestMapping("/report")
public class ReportController {

    private static final Logger logger = LoggerFactory.getLogger(ReportController.class);

    /**
     * Send the user to list of reports view.
     *
     * @param model
     * @param session
     * @return To the appropriate view
     * @author BJM
     * @since 20251009
     */
    @RequestMapping("")
    public String home(Model model, HttpSession session) {

        //BJM 20200602 Issue#1 Set the current date in the session
        logger.info("Running the reports controller base method");
        return "report/list";
    }

    /**
     * Method to send user to the score name report.
     *
     * @param model
     * @return view for list
     * @author Thomas McNally
     * @since 2026-10-29
     */
    @RequestMapping("/NHL/Position")
    public String reportPosition(Model model) {
        logger.info("Running the reports controller player position method");
        model.addAttribute("reportInput",new ReportNHL());
        return "report/reportPosition";
    }


    /**
     * Process the report - position
     *
     * @param model
     * @param reportNHL Object containing inputs for the report
     * @return view to show report
     * @author TJM
     * @since 2026-12-09
     */

    @RequestMapping("/nhl/position/submit")
    public String reportPositionSubmit(Model model, @ModelAttribute("reportInput") ReportNHL reportNHL) {
        System.out.println("Player Name:"+reportNHL.getLastName());

        //Write some model code to go to the db and get the appropriate assessments
        //Add them to a collection in the ReportSquash class
        NHLPlayerDAO playerDAO = new NHLPlayerDAO();
        ArrayList<PlayerTrackerData> theList = playerDAO.selectByNameAndPosition(reportNHL.getLastName(), reportNHL.getPosition());
        reportNHL.setPlayerTrackerData(theList);

        //Add a message in case the report does not contain any data
        if (theList != null && theList.isEmpty()) {
            model.addAttribute("message", "No assessments found for that name");
        }

        //Put object in model so it can be used on the view (html)
        model.addAttribute("reportInput", reportNHL);

        return "report/reportPosition"; //Send user to another view.
    }


}
