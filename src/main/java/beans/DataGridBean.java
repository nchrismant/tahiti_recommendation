package beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.RequestScoped;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import org.primefaces.PrimeFaces;

import complexEntity.Offer;



@ManagedBean
@RequestScoped
public class DataGridBean implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<Offer> offers;
    private Offer selectedOffer;
    
	public String backEntry() {
		return "entry?faces-redirect=true";
	}


    @ManagedProperty(value = "#{offerServiceBean}")
    private OfferServiceBean service;
    
	@ManagedProperty(value = "#{entryBean}")
	private EntryBean entryBean;
    

    @PostConstruct
    public void init() {
       service.init(entryBean);
       offers = service.getOffers();

//    	offers = new ArrayList<Offer>();
    }

    public List<Offer> getOffers() {
        return offers;
    }

    public void setService(OfferServiceBean service) {
        this.service = service;
    }
    
	public EntryBean getEntryBean() {
		return entryBean;
	}

	public void setEntryBean(EntryBean entryBean) {
		this.entryBean = entryBean;
	}
    

    public Offer getSelectedOffer() {
        return selectedOffer;
    }

    public void setSelectedOffer(Offer selectedOffer) {
        this.selectedOffer = selectedOffer;
    }

    public void clearMultiViewState() {
        FacesContext context = FacesContext.getCurrentInstance();
        String viewId = context.getViewRoot().getViewId();
        PrimeFaces.current().multiViewState().clearAll(viewId, true, this::showMessage);
    }
    
    private void showMessage(String clientId) {
        FacesContext.getCurrentInstance()
                .addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_INFO, clientId + " multiview state has been cleared out", null));
    }
    
}
